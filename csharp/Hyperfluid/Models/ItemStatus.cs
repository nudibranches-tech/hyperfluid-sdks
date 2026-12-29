// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Status of an item: <c>Accepted</c> when the organization's and the environment's lists both hold it,
/// <c>Proposed</c> otherwise. Only <c>Accepted</c> items are open.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ItemStatus>))]
public readonly partial record struct ItemStatus(string Value) : IStringEnum<ItemStatus>
{
    /// <summary><c>Accepted</c></summary>
    public static ItemStatus Accepted { get; } = new("Accepted");

    /// <summary><c>Proposed</c></summary>
    public static ItemStatus Proposed { get; } = new("Proposed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Accepted" or "Proposed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Accepted</c></summary>
        public const string Accepted = "Accepted";

        /// <summary><c>Proposed</c></summary>
        public const string Proposed = "Proposed";
    }

    static ItemStatus IStringEnum<ItemStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ItemStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
