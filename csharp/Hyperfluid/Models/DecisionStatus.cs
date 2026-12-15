// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DecisionStatus>))]
public readonly partial record struct DecisionStatus(string Value) : IStringEnum<DecisionStatus>
{
    /// <summary><c>proposed</c></summary>
    public static DecisionStatus Proposed { get; } = new("proposed");

    /// <summary><c>accepted</c></summary>
    public static DecisionStatus Accepted { get; } = new("accepted");

    /// <summary><c>superseded</c></summary>
    public static DecisionStatus Superseded { get; } = new("superseded");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "proposed" or "accepted" or "superseded";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>proposed</c></summary>
        public const string Proposed = "proposed";

        /// <summary><c>accepted</c></summary>
        public const string Accepted = "accepted";

        /// <summary><c>superseded</c></summary>
        public const string Superseded = "superseded";
    }

    static DecisionStatus IStringEnum<DecisionStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DecisionStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
