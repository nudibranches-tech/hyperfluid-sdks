// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which period a budget covers: one 2h slot, or the calendar month (D1).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BudgetWindow>))]
public readonly partial record struct BudgetWindow(string Value) : IStringEnum<BudgetWindow>
{
    /// <summary><c>slot</c></summary>
    public static BudgetWindow Slot { get; } = new("slot");

    /// <summary><c>month</c></summary>
    public static BudgetWindow Month { get; } = new("month");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "slot" or "month";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>slot</c></summary>
        public const string Slot = "slot";

        /// <summary><c>month</c></summary>
        public const string Month = "month";
    }

    static BudgetWindow IStringEnum<BudgetWindow>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BudgetWindow(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
