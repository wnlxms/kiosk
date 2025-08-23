let taps = 0;
let invisibleSomething = false;

function logUpdate() {
    fetch('/api/accesslogs/read', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        return response.json();
    })
    .then(logs => {
        console.log("첫 번째 로그:", logs[0]);
        let str = '';
        logs.forEach(log => {
            let style = '';
            if(log.ip !== '192.168.45.1') style = 'background-color:lightyellow;';
            str += `
                <tr style="${style}">
                    <td>${log.id}</td>
                    <td>${log.time}</td>
                    <td>${log.ip}</td>
                    <td>${log.device}</td>
                    <td>${log.browser}</td>
                    <td>${log.action}</td>
                </tr>
            `;
        });
        document.getElementById('logsBody').innerHTML = str;
    })
    .catch(error => {
        console.error('AJAX 요청 실패:', error);
    });
}

function tap(){
	if(taps == 5) return;
	taps++;
	if(taps == 5) invisibleSomething = true;
	if(invisibleSomething) return showIp();
}

function showIp() {
	fetch("/api/accesslogs/full")
		.then(res => res.json())
		.then(data => {
			
			let str = '';
			data.forEach(logs => {
				let style = '';
				if (logs.isNew == null) style = 'background-color:black; color:red;';
				else if (logs.ip != '192.168.45.1') style = 'background-color:lightyellow;';
				str += `
				    <tr style="${style}">
				        <td>${logs.id}</td>
				        <td>${logs.time}</td>
				        <td>${logs.ip}</td>
				        <td>${logs.device}</td>
				        <td>${logs.browser}</td>
				        <td>${logs.action}</td>
				    </tr>
				`;
			});
			document.getElementById('logsBody').innerHTML = str;
		})
		.catch(err => console.error(err));
}
