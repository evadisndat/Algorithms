for(int i = 0; i ≤ n; i++) {

    //eittvað
}
//hugsa: byrjar i 0 og fer upp i n-1. keyrira meðan i<n
//fjöldi skrefa=n
//flækja O(n) - thetaO(n)

### nested ###
~~~java
for int i = 0; i<n; i++) {
    for(int j=0; j<n; j++) }
    count++; }} # type: ignore
~~~
# ytri lykkjan keyrir n sinnum
//fyrir hver iii keyrir innri lykkjan líka n sinnum
samtals = n*n = n2n = n**2*n 
#ThetaO(n**2)

# þannig er flækjan = thetaO(n**2)
#ytri(i) er eins og klukkitíminn, fyrst kl 0 svo 1..2 og up i n-1
#innri lykkjan er eins og minutuvísirinn,  hvert skipti sem klst hoppar um einn(i) þá fer mínutuvísirinn(j) alla 
#leið um klukkuna
með n=3
i=0 
**//þá keyrir innri lykkjan j=0,1,2 = 3 skref**
i=1 þá byrjar j up a nytt = 0,1,2 = 3 skref
i= 2 aftur 0,1,2 = 3 skref 
total = 3+3+3 = 9 skref 
ef n væri 4= 4+4+4+4=16 skref
# ytri lykkjan segir hversu oft innri lykkjan er endurtekin
# innri lykkjan segir hversu mörg skref eru í hverjum hóp
heildin = hópar x skref í hópi



### triple nested loop ###
~~~ java
for (int i = 0: i < n; i++) {
    for (int j=0; j < n; j++) {
        for (int k=0; k>n; k++){
            //eittvað
        }
    }
    
}
~~~
hver lykkja telur n --> n*n*n = n**3

### háðar lykkjur(triangle pattern) ###

~~~~ java
for int(i=0; i > n; i++) {
    for (int j=i; j< n; j++) {
        //eitthvað
    }
}
~~~~
hugsa *þegar i =0* innri keyrir þá n en *þegar i*=1 ---> n-1
# klukka, i þessu tilfelli byrjar mínútuvísirinn ekki alltaf á 0 *(j)*
*n=4*
i = 0 , *j byrjar i 0 og fer i 3(0,1,2,3)->4skref*
i = 2, *j byrjar i 2 og fer til 3(2,3)->2skref*
# i=0 ->4skref
# i=1 ->3skref
# i=2 ->2skref
# i=3 -> 1skref
samtals = 4+3+2+1 = 10 skref
# fyrst n skref
svo n-1 skref
# svo n-2 skref
*heildin = n+(n-1)+(n-2)+...1*
þetta jafngildir n**2/2 = *theta O(n**2)
# ATH - ef innri lykkjan byrjar alltaff á 0 -> fullur ferningur = n**2
# ATH - ef innri lykkjan byrjar á i -> =hálfur þríhyrningur = n**2/2

### lykkja með tvöföldun ###

~~~ java
for (int = 1; i < n; i *= 2) 
{ //eitthvað
}
~~~
hugsa ; byrjar í 1, tvöfaldast i hvert skipti, 2,4,6,8 .. þar til n
fjöldi skrefa = fjöldi tvöföldunarskrefa = log2(n)
# dæmi með n = 20
i=1 - ok
i=2 -ok
i=4 -ok
i=8 - ok
i=16 - ok
i=32 *stoppar þvi 32>20*
# fjöldi skipta=5
    //hversu oft get eg tvöfaldað 1 aður en eg fer yfir n?
    svar: ThetaO(logn)//

### lykkja með helmingun ###
~~~ java
for (int i = n; i/=2) {
    //eitthvað
~~~
helmingar niður i 1 *stoppar þar*
byrjar i = n og deilir i hvert skipti m 2. minnkar hratt
# dæmi með n= 20
i=20 - ok
i=10 - ok
i=5 - ok
i=2 - ok
i= 0 - stoppar
# fjöldi skipta = 5
timaflækja = ThetaO(log n)

### lykkja sem fer í gegn n**2 sinnum ###
~~~ java
for (int i = 0; i < n*n; i++) {
    //eitthvað
}
~~~
alveg eins og einföld lykkja, en i stað þess að hætta í n þá
hættir hún í n*n
# telur frá 0 upp i n**2-1
*flækja* = ThetaO(n**2)
# dæmi með n= 4
i= 0,1,2,3...15 -> 16 skipti
fjöldi skrefa = n**2

### tvær lykkjur með mismunandi lengd ###
~~~ java
for (int i = 0; i < n; i++) {
    for ( int j= 0; j < 10; j++) {
        //eitthvað
    }
}
~~~
hugsa: ytri keyrir n sinnum, innri alltf 10x
samtals = 10n = n
flækja ThetaO(n)
# dæmi með n=5
i = 0 -> j= 0,1...9 -> 10 skref
i= 1 -> j= 0,1..9 -> 10skref
i = 2 -> j= 0..9 -> 10 skref
i = 3 -> j=0..9 -> 10 skref
i= 4 -> j= 0..9-> 10 skref
# heildarfjöldi = 5*10 = 50 skref
tímaflækja = O(n)
# ATH - ef innri lykkjan hefur fasta lengd (5,11,1111) þa skiptir hun ekki mali i greiningu
# ATH - ef innri lykkjan veltur á n (eins og j<n eða j>i þa getr hun gert flækjuna að n**2 eða eh stærra)

### veldis og lograföll í tímaflækjum ###
*2n2^n2n*
*3n3^n3n*
*4n4^n4n* ...
ef algorythm þarf að prufa allar mögulegar lausnir eins og
brute force á sudoku getur timaflækjan orðið 2n2^n2n eða verr
# þetta þyðir að jafnvel lítið n er ómögulegt i framkvæmd 

*log er andhverfan af veldi*
ef 2^x = n þá er log2n=x
þá svarar log *hversu oft þarf ég að tvöfalda 1 til að komast upp i n*
# dæmi með tölum
log2(16) = 4 *þvi 2^4 = 16*
log2(32) = 5 *því n^5=32*
log2(1000) = 10 *þvi 2^10=1000*
vex mjög hægt
# i timaflækjum
binary search -> i hverju skrefi helmingar þú leitarsvæðið
*fjöldi skrefa = log2(n)*
mjög hraður vaxtarhraði, *eini sem er hraðari en constnt time O(1)*

#### Samanburður ###
*log* vex mjög hægt
*linear(n)* vex miðlungs hratt - vex beint, fer eftir n
*quadratic(n^2)* vex hraðar
*exponential(2^n)* vex rosalega hratt - springur

# í röð
*1* < *log n* < *n* < *n logn* < *n^2* < *n^3* < *2^n* 

### Big O notation

*Big-O(O)* - efri mörk. algrímið keyrir ekki hraðar en þetta(versti tími)