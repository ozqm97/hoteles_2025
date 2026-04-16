function convertMillisecondsToDigitalClock(ms) {
		    const hours = Math.floor(ms / 3600); // 1 Hour = 36000 Milliseconds
		    const minutes = Math.floor((ms % 3600) / 60); // 1 Minutes = 60000 Milliseconds
		    const seconds = Math.floor(((ms % 360) % 60) / 1); // 1 Second = 1000 Milliseconds
		    return (minutes+'').padStart(2,'0')+":"+(seconds+'').padStart(2,'0');
			}