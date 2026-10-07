// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What class of failure hit a catalog.
/// </summary>
/// <remarks>
/// Carried separately from the message so the console can enrich the ones it
/// has something to say about (a trust failure earns the Data Dock's attached
/// CA bundles) without parsing engine text back out of a string, and so the UI
/// can tell "this connector is misconfigured" from "this connector is slow".
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CatalogFailureKind>))]
public readonly partial record struct CatalogFailureKind(string Value) : IStringEnum<CatalogFailureKind>
{
    /// <summary><c>certificate_trust</c></summary>
    public static CatalogFailureKind CertificateTrust { get; } = new("certificate_trust");

    /// <summary><c>timeout</c></summary>
    public static CatalogFailureKind Timeout { get; } = new("timeout");

    /// <summary><c>other</c></summary>
    public static CatalogFailureKind Other { get; } = new("other");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "certificate_trust" or "timeout" or "other";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>certificate_trust</c></summary>
        public const string CertificateTrust = "certificate_trust";

        /// <summary><c>timeout</c></summary>
        public const string Timeout = "timeout";

        /// <summary><c>other</c></summary>
        public const string Other = "other";
    }

    static CatalogFailureKind IStringEnum<CatalogFailureKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CatalogFailureKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
