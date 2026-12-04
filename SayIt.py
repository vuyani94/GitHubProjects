def sayIt(num):
    if num == 0:
        return "zero"

    ones = ["", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"]
    teens = ["ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"]
    tens = ["", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"]

    def helper(n):
        res = ""
        # Handle Hundreds
        if n >= 100:
            res += ones[n // 100] + " hundred"
            n %= 100
            if n > 0:
                res += " and "
        
        # Handle Tens and Ones
        if 10 <= n < 20:
            res += teens[n - 10]
        else:
            if n >= 20:
                res += tens[n // 10]
                if n % 10 > 0:
                    res += "-" + ones[n % 10]
            elif n > 0:
                res += ones[n]
        return res

    # Break the number into Thousands and Remainder
    thousands = num // 1000
    remainder = num % 1000

    result = ""
    
    if thousands > 0:
        result += helper(thousands) + " thousand"
        if remainder > 0:
            # Add "and" if the remainder is less than 100 (e.g., one thousand and five)
            if remainder < 100:
                result += " and "
            else:
                result += " "

    if remainder > 0 or num == 0:
        result += helper(remainder)

    return result.strip()

# Examples
rint(sayIt(000))
#rint(sayIt(003))
rint(sayIt(103))
rint(sayIt(40))
print(sayIt(123))      # one hundred and twenty-three
print(sayIt(1001))     # one thousand and one
print(sayIt(45000))    # forty-five thousand
print(sayIt(999999))   # nine hundred and ninety-nine thousand nine hundred and ninety-nine