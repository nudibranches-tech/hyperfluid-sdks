// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EgressOpeningSourceDto>))]
public readonly partial record struct EgressOpeningSourceDto(string Value) : IStringEnum<EgressOpeningSourceDto>
{
    /// <summary><c>storage_backend</c></summary>
    public static EgressOpeningSourceDto StorageBackend { get; } = new("storage_backend");

    /// <summary><c>escalation</c></summary>
    public static EgressOpeningSourceDto Escalation { get; } = new("escalation");

    /// <summary><c>other</c></summary>
    public static EgressOpeningSourceDto Other { get; } = new("other");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "storage_backend" or "escalation" or "other";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>storage_backend</c></summary>
        public const string StorageBackend = "storage_backend";

        /// <summary><c>escalation</c></summary>
        public const string Escalation = "escalation";

        /// <summary><c>other</c></summary>
        public const string Other = "other";
    }

    static EgressOpeningSourceDto IStringEnum<EgressOpeningSourceDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EgressOpeningSourceDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
