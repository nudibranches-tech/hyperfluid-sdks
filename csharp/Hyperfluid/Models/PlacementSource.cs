// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What chose the group: the workload's own spec, or one of the defaults.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PlacementSource>))]
public readonly partial record struct PlacementSource(string Value) : IStringEnum<PlacementSource>
{
    /// <summary><c>Explicit</c></summary>
    public static PlacementSource Explicit { get; } = new("Explicit");

    /// <summary><c>HarborDefault</c></summary>
    public static PlacementSource HarborDefault { get; } = new("HarborDefault");

    /// <summary><c>OrganizationDefault</c></summary>
    public static PlacementSource OrganizationDefault { get; } = new("OrganizationDefault");

    /// <summary><c>PlatformDefault</c></summary>
    public static PlacementSource PlatformDefault { get; } = new("PlatformDefault");

    /// <summary><c>NoDefault</c></summary>
    public static PlacementSource NoDefault { get; } = new("NoDefault");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "Explicit" or "HarborDefault" or "OrganizationDefault" or "PlatformDefault" or "NoDefault";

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

        /// <summary><c>NoDefault</c></summary>
        public const string NoDefault = "NoDefault";
    }

    static PlacementSource IStringEnum<PlacementSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PlacementSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
