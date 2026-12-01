// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which catalog a model name belongs to.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AiUsageModelKind>))]
public readonly partial record struct AiUsageModelKind(string Value) : IStringEnum<AiUsageModelKind>
{
    /// <summary><c>shared</c></summary>
    public static AiUsageModelKind Shared { get; } = new("shared");

    /// <summary><c>organization</c></summary>
    public static AiUsageModelKind Organization { get; } = new("organization");

    /// <summary><c>external</c></summary>
    public static AiUsageModelKind External { get; } = new("external");

    /// <summary><c>unknown</c></summary>
    public static AiUsageModelKind Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "shared" or "organization" or "external" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>shared</c></summary>
        public const string Shared = "shared";

        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";

        /// <summary><c>external</c></summary>
        public const string External = "external";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static AiUsageModelKind IStringEnum<AiUsageModelKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AiUsageModelKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
