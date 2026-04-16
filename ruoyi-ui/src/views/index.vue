<template>
    <div id="building">
        <div id="clock">
            <clock :time="time"></clock>
        </div>
    </div>
</template>

<script>
import Clock from 'vue-clock2';
export default {
    components: { Clock },
}
</script>


<style>
#building{
    background:url("../assets/images/MainBackground.jpg");
    width:100%;
    height:100%;
    position:fixed;
    background-size:100% 100%;
  }
  #clock{
    height: 50px;
    weight: 50px;
    padding-top: 20px;
    padding-left: 20px;
  }
  #welcome{
    position: absolute;
	top: 0;
	left: 0;
	right: 0;
	bottom: 0;
    font-size: 100px;
    color: rgb(0, 166, 255);
    
  }
</style>