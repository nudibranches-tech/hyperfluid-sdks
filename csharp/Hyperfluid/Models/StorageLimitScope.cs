// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The level a cell sits at.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<StorageLimitScope>))]
public readonly partial record struct StorageLimitScope(string Value) : IStringEnum<StorageLimitScope>
{
    /// <summary><c>backend</c></summary>
    public static StorageLimitScope Backend { get; } = new("backend");

    /// <summary><c>product</c></summary>
    public static StorageLimitScope Product { get; } = new("product");

    /// <summary><c>backend_product</c></summary>
    public static StorageLimitScope BackendProduct { get; } = new("backend_product");

    /// <summary><c>max_volume_gb</c></summary>
    public static StorageLimitScope MaxVolumeGb { get; } = new("max_volume_gb");

    /// <summary><c>max_volumes</c></summary>
    public static StorageLimitScope MaxVolumes { get; } = new("max_volumes");

    /// <summary><c>total</c></summary>
    public static StorageLimitScope Total { get; } = new("total");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "backend" or "product" or "backend_product" or "max_volume_gb" or "max_volumes" or "total";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>backend</c></summary>
        public const string Backend = "backend";

        /// <summary><c>product</c></summary>
        public const string Product = "product";

        /// <summary><c>backend_product</c></summary>
        public const string BackendProduct = "backend_product";

        /// <summary><c>max_volume_gb</c></summary>
        public const string MaxVolumeGb = "max_volume_gb";

        /// <summary><c>max_volumes</c></summary>
        public const string MaxVolumes = "max_volumes";

        /// <summary><c>total</c></summary>
        public const string Total = "total";
    }

    static StorageLimitScope IStringEnum<StorageLimitScope>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator StorageLimitScope(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
