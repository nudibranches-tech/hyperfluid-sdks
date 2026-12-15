// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// An item the Builder drafted for a person's instruction (ADR-0060 D13.3): still <c>proposed</c> (it
/// waits for the person in the Change's proposal and is not in the branch yet), or <c>kept</c> (the
/// person kept it as the Builder wrote it; the mark goes once anyone rewrites the item).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AiDrafted>))]
public readonly partial record struct AiDrafted(string Value) : IStringEnum<AiDrafted>
{
    /// <summary><c>proposed</c></summary>
    public static AiDrafted Proposed { get; } = new("proposed");

    /// <summary><c>kept</c></summary>
    public static AiDrafted Kept { get; } = new("kept");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "proposed" or "kept";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>proposed</c></summary>
        public const string Proposed = "proposed";

        /// <summary><c>kept</c></summary>
        public const string Kept = "kept";
    }

    static AiDrafted IStringEnum<AiDrafted>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AiDrafted(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
