package school.hei;
import java.time.LocalDate;

public abstract class Match {
 private int id ;
 private String name ;
 private LocalDate date ;
 private String endroit;

 public Match(int id, String name, LocalDate date, String endroit) {
  this.id = id;
  this.name = name;
  this.date = date;
  this.endroit = endroit;
 }

 public int getId() {
  return id;
 }

 public void setId(int id) {
  this.id = id;
 }

 public String getEndroit() {
  return endroit;
 }

 public void setEndroit(String endroit) {
  this.endroit = endroit;
 }

 public LocalDate getDate() {
  return date;
 }

 public void setDate(LocalDate date) {
  this.date = date;
 }

 public String getName() {
  return name;
 }

 public void setName(String name) {
  this.name = name;
 }
 public abstract String MatchOfficiel();
}
