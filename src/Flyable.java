public interface Flyable { 
    
    //interface is used for unrelated classes like bird and airoplane
    //Defines flyin capability for unrelated classes

    void fly(); 
    
    //method that all related classes should implement
    //It is implicitly public and abstract
}