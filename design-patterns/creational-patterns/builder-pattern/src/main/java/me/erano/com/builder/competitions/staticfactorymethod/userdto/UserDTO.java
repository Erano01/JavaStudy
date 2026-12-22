package me.erano.com.builder.competitions.staticfactorymethod.userdto;

import java.time.LocalDate;
import java.time.Period;

// Product -> ekranda gösterilecek kullanıcı bilgisi
// Gerçek bir kütüphaneden alınmadı.
//
// Neden Builder değil:
//   Alan az ve hepsi zorunlu, değerlerin tamamı tek bir kaynaktan (User) gelir. Adım adım kurulacak bir şey yoktur.
//   Builder kullanılsaydı bir alan unutulabilir ve hata ancak çalışma anında görülürdü. Record'un constructor'ında
//   eksik alan derlenmez.
//
// Record'dan önce bu iş static nested builder ile yapılırdı, çünkü immutable bir sınıf yazmak uzundu.
//
// Builder ne zaman kazanır: alanlar çoğalır ve bir kısmı isteğe bağlı olursa (staticnested.okhttp.request ile karşılaştır).
public record UserDTO(String name, String address, int age) {

    // static factory method -> dönüşümün kuralları tek yerde
    // today parametreyle gelir, LocalDate.now() burada çağrılsaydı sonuç güne göre değişir ve test edilemezdi.
    public static UserDTO from(User user, LocalDate today) {
        return new UserDTO(
                user.getFirstName() + " " + user.getLastName(),
                format(user.getAddress()),
                Period.between(user.getBirthday(), today).getYears());
    }

    private static String format(Address address) {
        return address.getHouseNumber() + ", " + address.getStreet() + "\n"
                + address.getCity() + "\n"
                + address.getState() + " " + address.getZipcode();
    }
}
