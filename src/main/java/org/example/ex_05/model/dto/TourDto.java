package org.example.ex_05.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.example.ex_05.validator.ValidDate;
import org.example.ex_05.validator.ValidPrice;

import java.time.LocalDate;

@ValidPrice
@ValidDate
public class TourDto {

    @Pattern(regexp = "^(VN|INT)_\\d{5}$", message = "Mã tour không đúng định dạng")
    private String tourCode;

    @Min(value = 1, message = "Giá phải > 0")
    private Long adultPrice;

    @Min(value = 1, message = "Giá phải > 0")
    private Long childPrice;

    private LocalDate startDate;

    private LocalDate endDate;

    public TourDto() {}
    public TourDto(String tourCode, Long adultPrice, Long childPrice, LocalDate startDate, LocalDate endDate) {
        this.tourCode = tourCode;
        this.adultPrice = adultPrice;
        this.childPrice = childPrice;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public Long getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(Long adultPrice) {
        this.adultPrice = adultPrice;
    }

    public Long getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(Long childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
