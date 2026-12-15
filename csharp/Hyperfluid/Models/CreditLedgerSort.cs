// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of the credit statement (<c>sort</c> on <c>GET .../credits/ledger</c>).
/// A closed vocabulary: the repository maps each variant to a fixed <c>ORDER BY</c>
/// fragment, so caller input never reaches the SQL.
/// </summary>
/// <remarks>
/// Only the two orders a statement reads sensibly in. Each line carries the
/// balance it left behind (<c>balance_after_micro_credits</c>, stored when the line
/// was written), so the value stays right in any order, but a running balance
/// only reads as one in time order.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CreditLedgerSort>))]
public readonly partial record struct CreditLedgerSort(string Value) : IStringEnum<CreditLedgerSort>
{
    /// <summary><c>created_at</c></summary>
    public static CreditLedgerSort CreatedAt { get; } = new("created_at");

    /// <summary><c>amount</c></summary>
    public static CreditLedgerSort Amount { get; } = new("amount");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "created_at" or "amount";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>created_at</c></summary>
        public const string CreatedAt = "created_at";

        /// <summary><c>amount</c></summary>
        public const string Amount = "amount";
    }

    static CreditLedgerSort IStringEnum<CreditLedgerSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CreditLedgerSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
