package com.indivaragroup.lambda.exam.property;


import com.indivaragroup.lambda.exam.property.data.PropertyDataProvider;
import com.indivaragroup.lambda.exam.property.service.PropertyService;

public class PropertyMain {
    public static void main(String[] args) {
        PropertyDataProvider propertyDataProvider = new PropertyDataProvider();
        PropertyService propertyService = new PropertyService();

        //Task 1
        //propertyDataProvider.tampilkanSemuaProperty();

        //Task 2
        //propertyService.propertyNotSold();

        //Task 3
        //propertyService.sortHarga("asc");
        //propertyService.sortHarga("desc");

        //Task 4
        //propertyService.filterStreamProperty();

        //Task 5
        //propertyService.transformAttributeProperty();

        //Task 6
        //propertyService.totalHargaNotSold();

        //Task 7
        //propertyService.groupProperty();

        //Task 8
        //propertyService.supplierProperty();

        //Task 9
        //propertyService.sortChainedComparator();

        //Task 10
        propertyService.generateReport();

    }
}
