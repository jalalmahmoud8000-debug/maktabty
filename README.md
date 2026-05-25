# Maktabty - Personal Library Manager

## التشغيل
```bash
mvn clean javafx:run
```

## Dependencies
- Java 17+
- Maven 3.9+
- JavaFX 21
- SQLite JDBC

## البنية
يتبع نمط MVC مع الحزم:
- model
- view (FXML)
- controller
- database
- service
- utils
- dao

## الميزات
- إدارة الكتب (CRUD)
- البحث بالعنوان
- ترتيب حسب نسبة الإنجاز
- ربط الكتب بالعلامات (Many-to-Many)
- تصدير CSV
- واجهة Dark Mode
