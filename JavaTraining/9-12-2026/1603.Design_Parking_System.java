class ParkingSystem {
    static int big;
    static int medium;
    static int small;
    public ParkingSystem(int big, int medium, int small) {
        this.big=big;
        this.medium=medium;
        this.small=small;
    }
    
    public boolean addCar(int carType) {
        if(carType==1){
            if(this.big>0){
                this.big -=1;
                return true;
            }else{
                return false;
            }
        }if(carType==2){
            if(this.medium>…;
                return true;
            }else{
                return false;
            }
        }if(carType==3){
            if(this.small>0){
                this.small -= 1;
                return true;
            }else{
                return false;
            }
        }
            return false;
    }
}

/**
 * Your ParkingSystem object will be instantiated and called as such:
 * ParkingSystem obj = new ParkingSystem(big, medium, small);
 * boolean param_1 = obj.addCar(carType);
 */
