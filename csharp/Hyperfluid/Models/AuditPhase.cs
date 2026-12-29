// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which moment of a call a record describes.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AuditPhase>))]
public readonly partial record struct AuditPhase(string Value) : IStringEnum<AuditPhase>
{
    /// <summary><c>intent</c></summary>
    public static AuditPhase Intent { get; } = new("intent");

    /// <summary><c>outcome</c></summary>
    public static AuditPhase Outcome { get; } = new("outcome");

    /// <summary><c>refusal</c></summary>
    public static AuditPhase Refusal { get; } = new("refusal");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "intent" or "outcome" or "refusal";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>intent</c></summary>
        public const string Intent = "intent";

        /// <summary><c>outcome</c></summary>
        public const string Outcome = "outcome";

        /// <summary><c>refusal</c></summary>
        public const string Refusal = "refusal";
    }

    static AuditPhase IStringEnum<AuditPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AuditPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
