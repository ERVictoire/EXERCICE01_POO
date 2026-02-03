package net.ista2025.bac2IFI;

import java.time.LocalDate;

enum StatutFacture{
    NON_PAYE, PARTIELLE, PAYEE
}
enum StatutPaiement{
    INITIE, EN_ATTENTE, TERMINE, ECHEC
}
//1. Creation de classe
class Etudiant {
    //2. Creation des attributs
    private static int numeroOrdre;
    private static String matricule;
    private static String nomComplet;
    private static String numeroTelephone;
    private static String promotion;
    private static String filiere;

    //3. Créer le constructeur
    public Etudiant(int numeroOrdre, String matricule, String nomComplet, String numeroTelephone, String promotion, String filiere){
        Etudiant.numeroOrdre = numeroOrdre;
        Etudiant.matricule = matricule;
        Etudiant.nomComplet = nomComplet;
        Etudiant.numeroTelephone = numeroTelephone;
        Etudiant.promotion = promotion;
        Etudiant.filiere = filiere;
    }
    //4. Créer les getters et setters
    int getNumeroOrdre (){
        return numeroOrdre;
    }
    public void setNumeroOrdre (int numeroOrdre){
        Etudiant.numeroOrdre = numeroOrdre;
    }
    String getMatricule(){
        return matricule;
    }
    public void setMatricule(String matricule){
        Etudiant.matricule = matricule;
    }
    String getNomComplet(){
        return nomComplet;
    }
    public void setNomComplet(String nomComplet){
        Etudiant.nomComplet = nomComplet;
    }
    String getNumeroTelephone(){
        return numeroTelephone;
    }
    public void setNumeroTelephone(String numeroTelephone){
        Etudiant.numeroTelephone = numeroTelephone;
    }
    String getPromotion(){
        return promotion;
    }
    public void setPromotion(String promotion){
        Etudiant.promotion = promotion;
    }
    String getFiliere(){
        return filiere;
    }
    public void setFiliere(String filiere){
        Etudiant.filiere = filiere;
    }
}
class Facture {

    private static String id;
    private static String periode;
    private static double montantTotal;
    private static double montantPaye;
    private static StatutFacture statut;
    private static String etudiantId;


    public Facture (String id, String periode, double montantTotal, double montantPaye, StatutFacture statut, String etudiantId){
        Facture.id = id;
        Facture.periode = periode;
        Facture.montantTotal = montantTotal;
        Facture.montantPaye = 0;
        Facture.statut = StatutFacture.NON_PAYE;
        Facture.etudiantId = etudiantId;
    }
    String getId(){
        return id;
    }
    public void setId(String id){
        Facture.id = id;
    }
    String getPeriode(){
        return periode;
    }
    public void setPeriode(String periode){
        Facture.periode = periode;
    }
    double getMontantTotal(){
        return montantTotal;
    }
    public void setMontantTotal(double montantTotal){
        Facture.montantTotal = montantTotal;
    }
    double getMontantPaye(){
        return montantPaye;
    }
    public void setMontantPaye(double montantPaye){
        Facture.montantPaye = montantPaye;
    }
    StatutFacture getStatut(){
        return statut;
    }
    public void SetStatut(StatutFacture statut){
        Facture.statut = statut;
    }
    String getEtudiantId(){
        return etudiantId;
    }
    public void SetEtudiantId(String etudiantId){
        Facture.etudiantId = etudiantId;
    }
    public void appliquerPaiement(double montant){
        Facture.montantPaye += montant;
        if (montant <= 0){
            Facture.statut = StatutFacture.NON_PAYE;
        }
        else if(montant < montantTotal){
            Facture.statut = StatutFacture.PARTIELLE;
        }
        else{
            statut = StatutFacture.PAYEE;
        }
    }
}
class Paiment{
    private static String id;
    private static LocalDate date;
    private static double montant;
    private static String methode;
    private static StatutPaiement statut;
    private static String referenceProvider;
    private static String factureId;

    public Paiment(String id, LocalDate date, double montant, String methode, StatutPaiement statut, String referenceProvider, String factureId){
        Paiment.id = id;
        Paiment.date = date;
        Paiment.montant = montant;
        Paiment.methode = methode;
        Paiment.statut = StatutPaiement.INITIE;
        Paiment.referenceProvider = referenceProvider;
        Paiment.factureId = factureId;
    }
    public static String getId() {
        return id;
    }
    public static void setId(String id) {
        Paiment.id = id;
    }
    public static LocalDate getDate() {
        return date;
    }
    public static void setDate(LocalDate date) {
        Paiment.date = date;
    }
    public static double getMontant() {
        return montant;
    }
    public static void setMontant(double montant) {
        Paiment.montant = montant;
    }
    public static String getMethode() {
        return methode;
    }
    public static void setMethode(String methode) {
        Paiment.methode = methode;
    }
    public static StatutPaiement getStatut() {
        return statut;
    }
    public static void setStatut(StatutPaiement statut) {
        Paiment.statut = statut;
    }

    public static String getReferenceProvider() {
        return referenceProvider;
    }
    public static void setReferenceProvider(String referenceProvider) {
        Paiment.referenceProvider = referenceProvider;
    }

    public static String getFactureId() {
        return factureId;
    }
    public static void setFactureId(String factureId) {
        Paiment.factureId = factureId;
    }
}
class PayementRequest {
    private static String paiementId;
    private  static double montant;
    private static String compte;

    public PayementRequest (String paiementId, double montant, String compte){
        PayementRequest.paiementId = paiementId;
        PayementRequest.montant = montant;
        PayementRequest.compte =compte;
    }
    public static String getPaiementId() {
        return paiementId;
    }
    public static void setPaiementId(String paiementId) {
        PayementRequest.paiementId = paiementId;
    }
    public static double getMontant() {
        return montant;
    }
    public static void setMontant(double montant) {
        PayementRequest.montant = montant;
    }
    public static String getCompte() {
        return compte;
    }
    public static void setCompte(String compte) {
        PayementRequest.compte = compte;
    }
}
class PayementResult{
    private static StatutPaiement statut;
    private static String reference;

    public PayementResult (StatutPaiement statut, String reference){
        PayementResult.reference = reference;
        PayementResult.statut = StatutPaiement.INITIE;
    }
    public static StatutPaiement getStatut() {
        return statut;
    }
    public static void setStatut(StatutPaiement statut) {
        PayementResult.statut = statut;
    }
    public static String getReference() {
        return reference;
    }
    public static void setReference(String reference) {
        PayementResult.reference = reference;
    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

    }
}
