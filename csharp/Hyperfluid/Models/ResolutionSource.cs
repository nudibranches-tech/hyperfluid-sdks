// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The level that answered.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ResolutionSource>))]
public readonly partial record struct ResolutionSource(string Value) : IStringEnum<ResolutionSource>
{
    /// <summary><c>Explicit</c></summary>
    public static ResolutionSource Explicit { get; } = new("Explicit");

    /// <summary><c>HarborDefault</c></summary>
    public static ResolutionSource HarborDefault { get; } = new("HarborDefault");

    /// <summary><c>OrganizationDefault</c></summary>
    public static ResolutionSource OrganizationDefault { get; } = new("OrganizationDefault");

    /// <summary><c>PlatformDefault</c></summary>
    public static ResolutionSource PlatformDefault { get; } = new("PlatformDefault");

    /// <summary><c>HelmFallback</c></summary>
    public static ResolutionSource HelmFallback { get; } = new("HelmFallback");

    /// <summary><c>ClusterDefault</c></summary>
    public static ResolutionSource ClusterDefault { get; } = new("ClusterDefault");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "Explicit"
                or "HarborDefault"
                or "OrganizationDefault"
                or "PlatformDefault"
                or "HelmFallback"
                or "ClusterDefault";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Explicit</c></summary>
        public const string Explicit = "Explicit";

        /// <summary><c>HarborDefault</c></summary>
        public const string HarborDefault = "HarborDefault";

        /// <summary><c>OrganizationDefault</c></summary>
        public const string OrganizationDefault = "OrganizationDefault";

        /// <summary><c>PlatformDefault</c></summary>
        public const string PlatformDefault = "PlatformDefault";

        /// <summary><c>HelmFallback</c></summary>
        public const string HelmFallback = "HelmFallback";

        /// <summary><c>ClusterDefault</c></summary>
        public const string ClusterDefault = "ClusterDefault";
    }

    static ResolutionSource IStringEnum<ResolutionSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ResolutionSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
