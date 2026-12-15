// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of an environment's virtual machine list. A closed
/// vocabulary: the repository maps each variant to a fixed <c>ORDER BY</c>
/// fragment, so caller input never reaches the SQL.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VirtualMachineSort>))]
public readonly partial record struct VirtualMachineSort(string Value) : IStringEnum<VirtualMachineSort>
{
    /// <summary><c>name</c></summary>
    public static VirtualMachineSort Name { get; } = new("name");

    /// <summary><c>phase</c></summary>
    public static VirtualMachineSort Phase { get; } = new("phase");

    /// <summary><c>cpu</c></summary>
    public static VirtualMachineSort Cpu { get; } = new("cpu");

    /// <summary><c>memory</c></summary>
    public static VirtualMachineSort Memory { get; } = new("memory");

    /// <summary><c>image_key</c></summary>
    public static VirtualMachineSort ImageKey { get; } = new("image_key");

    /// <summary><c>ip_address</c></summary>
    public static VirtualMachineSort IpAddress { get; } = new("ip_address");

    /// <summary><c>created_at</c></summary>
    public static VirtualMachineSort CreatedAt { get; } = new("created_at");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "name" or "phase" or "cpu" or "memory" or "image_key" or "ip_address" or "created_at";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>name</c></summary>
        public const string Name = "name";

        /// <summary><c>phase</c></summary>
        public const string Phase = "phase";

        /// <summary><c>cpu</c></summary>
        public const string Cpu = "cpu";

        /// <summary><c>memory</c></summary>
        public const string Memory = "memory";

        /// <summary><c>image_key</c></summary>
        public const string ImageKey = "image_key";

        /// <summary><c>ip_address</c></summary>
        public const string IpAddress = "ip_address";

        /// <summary><c>created_at</c></summary>
        public const string CreatedAt = "created_at";
    }

    static VirtualMachineSort IStringEnum<VirtualMachineSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VirtualMachineSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
