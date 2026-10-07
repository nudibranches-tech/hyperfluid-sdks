// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a Trino catalog is surfaced through Bifrost and the unified catalog.
/// </summary>
/// <remarks>
/// No <c>catalog_exposures</c> row for a catalog is equivalent to [<c>ExposureMode::All</c>]
/// — the historical "everything is visible" behavior — so only catalogs that
/// opt into curation pay the lookup.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ExposureMode>))]
public readonly partial record struct ExposureMode(string Value) : IStringEnum<ExposureMode>
{
    /// <summary><c>all</c></summary>
    public static ExposureMode All { get; } = new("all");

    /// <summary><c>selected</c></summary>
    public static ExposureMode Selected { get; } = new("selected");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "all" or "selected";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>all</c></summary>
        public const string All = "all";

        /// <summary><c>selected</c></summary>
        public const string Selected = "selected";
    }

    static ExposureMode IStringEnum<ExposureMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ExposureMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
