// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EvidenceLinkKind>))]
public readonly partial record struct EvidenceLinkKind(string Value) : IStringEnum<EvidenceLinkKind>
{
    /// <summary><c>logs</c></summary>
    public static EvidenceLinkKind Logs { get; } = new("logs");

    /// <summary><c>metrics</c></summary>
    public static EvidenceLinkKind Metrics { get; } = new("metrics");

    /// <summary><c>deploys</c></summary>
    public static EvidenceLinkKind Deploys { get; } = new("deploys");

    /// <summary><c>status</c></summary>
    public static EvidenceLinkKind Status { get; } = new("status");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "logs" or "metrics" or "deploys" or "status";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>logs</c></summary>
        public const string Logs = "logs";

        /// <summary><c>metrics</c></summary>
        public const string Metrics = "metrics";

        /// <summary><c>deploys</c></summary>
        public const string Deploys = "deploys";

        /// <summary><c>status</c></summary>
        public const string Status = "status";
    }

    static EvidenceLinkKind IStringEnum<EvidenceLinkKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EvidenceLinkKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
