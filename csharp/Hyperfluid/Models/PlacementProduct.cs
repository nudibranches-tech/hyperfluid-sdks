// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A product whose workloads are placed. The wire form is the variant name
/// (PascalCase, no <c>rename_all</c>), like <c>VolumeProduct</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PlacementProduct>))]
public readonly partial record struct PlacementProduct(string Value) : IStringEnum<PlacementProduct>
{
    /// <summary><c>VirtualMachine</c></summary>
    public static PlacementProduct VirtualMachine { get; } = new("VirtualMachine");

    /// <summary><c>DevWorkstation</c></summary>
    public static PlacementProduct DevWorkstation { get; } = new("DevWorkstation");

    /// <summary><c>ContainerApp</c></summary>
    public static PlacementProduct ContainerApp { get; } = new("ContainerApp");

    /// <summary><c>ManagedPostgreSQL</c></summary>
    public static PlacementProduct ManagedPostgreSql { get; } = new("ManagedPostgreSQL");

    /// <summary><c>CodeSession</c></summary>
    public static PlacementProduct CodeSession { get; } = new("CodeSession");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "VirtualMachine" or "DevWorkstation" or "ContainerApp" or "ManagedPostgreSQL" or "CodeSession";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>VirtualMachine</c></summary>
        public const string VirtualMachine = "VirtualMachine";

        /// <summary><c>DevWorkstation</c></summary>
        public const string DevWorkstation = "DevWorkstation";

        /// <summary><c>ContainerApp</c></summary>
        public const string ContainerApp = "ContainerApp";

        /// <summary><c>ManagedPostgreSQL</c></summary>
        public const string ManagedPostgreSql = "ManagedPostgreSQL";

        /// <summary><c>CodeSession</c></summary>
        public const string CodeSession = "CodeSession";
    }

    static PlacementProduct IStringEnum<PlacementProduct>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PlacementProduct(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
