// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a ceiling is measured over.
/// </summary>
/// <remarks>
/// Three of the four are rolling. A calendar window lets a caller spend its
/// whole day in the last minute of one and again in the first minute of the
/// next, which is exactly the burst a ceiling exists to prevent. <c>Monthly</c> is
/// the calendar month anyway, because that is what an invoice is and a monthly
/// ceiling that straddles two invoices explains nothing to the person reading
/// them.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SpendWindow>))]
public readonly partial record struct SpendWindow(string Value) : IStringEnum<SpendWindow>
{
    /// <summary><c>rolling4h</c></summary>
    public static SpendWindow Rolling4h { get; } = new("rolling4h");

    /// <summary><c>daily</c></summary>
    public static SpendWindow Daily { get; } = new("daily");

    /// <summary><c>weekly</c></summary>
    public static SpendWindow Weekly { get; } = new("weekly");

    /// <summary><c>monthly</c></summary>
    public static SpendWindow Monthly { get; } = new("monthly");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "rolling4h" or "daily" or "weekly" or "monthly";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>rolling4h</c></summary>
        public const string Rolling4h = "rolling4h";

        /// <summary><c>daily</c></summary>
        public const string Daily = "daily";

        /// <summary><c>weekly</c></summary>
        public const string Weekly = "weekly";

        /// <summary><c>monthly</c></summary>
        public const string Monthly = "monthly";
    }

    static SpendWindow IStringEnum<SpendWindow>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SpendWindow(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
