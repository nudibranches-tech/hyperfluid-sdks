// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A product whose volumes the catalogue places. The wire form is the variant
/// name (PascalCase, no <c>rename_all</c>).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VolumeProduct>))]
public readonly partial record struct VolumeProduct(string Value) : IStringEnum<VolumeProduct>
{
    /// <summary><c>ContainerApp</c></summary>
    public static VolumeProduct ContainerApp { get; } = new("ContainerApp");

    /// <summary><c>ContainerAppShared</c></summary>
    public static VolumeProduct ContainerAppShared { get; } = new("ContainerAppShared");

    /// <summary><c>ManagedPostgreSQL</c></summary>
    public static VolumeProduct ManagedPostgreSql { get; } = new("ManagedPostgreSQL");

    /// <summary><c>Kafka</c></summary>
    public static VolumeProduct Kafka { get; } = new("Kafka");

    /// <summary><c>Trino</c></summary>
    public static VolumeProduct Trino { get; } = new("Trino");

    /// <summary><c>ComputeDockHome</c></summary>
    public static VolumeProduct ComputeDockHome { get; } = new("ComputeDockHome");

    /// <summary><c>NextflowWork</c></summary>
    public static VolumeProduct NextflowWork { get; } = new("NextflowWork");

    /// <summary><c>VirtualMachine</c></summary>
    public static VolumeProduct VirtualMachine { get; } = new("VirtualMachine");

    /// <summary><c>DevWorkstation</c></summary>
    public static VolumeProduct DevWorkstation { get; } = new("DevWorkstation");

    /// <summary><c>DevWorkstationOci</c></summary>
    public static VolumeProduct DevWorkstationOci { get; } = new("DevWorkstationOci");

    /// <summary><c>CiRunner</c></summary>
    public static VolumeProduct CiRunner { get; } = new("CiRunner");

    /// <summary><c>VirtualMachineVolume</c></summary>
    public static VolumeProduct VirtualMachineVolume { get; } = new("VirtualMachineVolume");

    /// <summary><c>CodeSession</c></summary>
    public static VolumeProduct CodeSession { get; } = new("CodeSession");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "ContainerApp"
                or "ContainerAppShared"
                or "ManagedPostgreSQL"
                or "Kafka"
                or "Trino"
                or "ComputeDockHome"
                or "NextflowWork"
                or "VirtualMachine"
                or "DevWorkstation"
                or "DevWorkstationOci"
                or "CiRunner"
                or "VirtualMachineVolume"
                or "CodeSession";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ContainerApp</c></summary>
        public const string ContainerApp = "ContainerApp";

        /// <summary><c>ContainerAppShared</c></summary>
        public const string ContainerAppShared = "ContainerAppShared";

        /// <summary><c>ManagedPostgreSQL</c></summary>
        public const string ManagedPostgreSql = "ManagedPostgreSQL";

        /// <summary><c>Kafka</c></summary>
        public const string Kafka = "Kafka";

        /// <summary><c>Trino</c></summary>
        public const string Trino = "Trino";

        /// <summary><c>ComputeDockHome</c></summary>
        public const string ComputeDockHome = "ComputeDockHome";

        /// <summary><c>NextflowWork</c></summary>
        public const string NextflowWork = "NextflowWork";

        /// <summary><c>VirtualMachine</c></summary>
        public const string VirtualMachine = "VirtualMachine";

        /// <summary><c>DevWorkstation</c></summary>
        public const string DevWorkstation = "DevWorkstation";

        /// <summary><c>DevWorkstationOci</c></summary>
        public const string DevWorkstationOci = "DevWorkstationOci";

        /// <summary><c>CiRunner</c></summary>
        public const string CiRunner = "CiRunner";

        /// <summary><c>VirtualMachineVolume</c></summary>
        public const string VirtualMachineVolume = "VirtualMachineVolume";

        /// <summary><c>CodeSession</c></summary>
        public const string CodeSession = "CodeSession";
    }

    static VolumeProduct IStringEnum<VolumeProduct>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VolumeProduct(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
