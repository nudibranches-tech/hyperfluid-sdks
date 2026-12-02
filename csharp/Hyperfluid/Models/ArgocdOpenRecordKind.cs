// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdOpenRecordKind>))]
public readonly partial record struct ArgocdOpenRecordKind(string Value) : IStringEnum<ArgocdOpenRecordKind>
{
    /// <summary><c>pause</c></summary>
    public static ArgocdOpenRecordKind Pause { get; } = new("pause");

    /// <summary><c>revision_override</c></summary>
    public static ArgocdOpenRecordKind RevisionOverride { get; } = new("revision_override");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pause" or "revision_override";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pause</c></summary>
        public const string Pause = "pause";

        /// <summary><c>revision_override</c></summary>
        public const string RevisionOverride = "revision_override";
    }

    static ArgocdOpenRecordKind IStringEnum<ArgocdOpenRecordKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdOpenRecordKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
