# Watering Controller
## Starting, stopping and restarting
Controlled by a systemd service

Need to SSH into the Pi to issue these commands (`ssh watering@wateringcontroller`)

To (re)start and view the output:
```shell
sudo systemctl restart WateringController && journalctl -eb -f --lines 1 -u WateringController
```

To stop the service:  
```shell
sudo systemctl stop WateringController
```

To start the service:  
```shell
sudo systemctl start WateringController
```

To restart the service:  
```shell
sudo systemctl restart WateringController
```

## Building
To build the jar, run this command: `mvn package`

## Deploying
To deploy, copy `target\WateringController-1.0-SNAPSHOT.jar` to the pi at `~/Documents/WateringController/target/`

To do this from the commandline you can use rclone with the following command:  
```shell
rclone sync target\WateringController-1.0-SNAPSHOT.jar wateringc:Documents\WateringController\target\ --fast-list --progress
```

## Configuration
`MAX_PERIOD_WITHOUT_WATERING` is the maximum period that the system will go without triggering the watering  
`MIN_PERIOD_BETWEEN_WATERING` is the minimum period before the system will triggering the watering again  
`PUMP_TIME_MS` is how long the pump will run for when triggered  
`MAX_RUN_COUNT` is how many times the pump will trigger before the water tank needs to be refilled  

Note: if changing the run time the total of `PUMP_TIME_MS * MAX_RUN_COUNT` must still be the same after the change
(i.e., if you multiply `PUMP_TIME_MS` by 3, then you should divide `MAX_RUN_COUNT` by 3)

## Misc
### Changing the WiFi password
To change the wifi password, you edit the file `/etc/NetworkManager/system-connections/{network-name}.nmconnection`

Example:
```shell
sudo nano /etc/NetworkManager/system-connections/TP-Link_2DAC.nmconnection
```

Change the line `psk=` to have the new password, then change it on the router.

You can also use the commands in `nmcli` to manage the WiFi connections.

### Adjusting the sprinkler taps
When the tap is pointing in line with the pipe then it is fully open, and pointing 90&deg; to the pipe then it is closed

### How to reset the run count after refilling the water tank
Edit the state file with the following command:
```shell
sudo nano ~/Documents/WateringController/state.yaml
```

Change the line with `runCount` to be
```yaml
runCount: 0
```
