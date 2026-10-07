// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The dimensions that can be capacity-constrained.
/// </summary>
/// <remarks>
/// <para>
/// Profile limits use integer columns (<c>max_vcpu</c> cores, <c>max_ram_gb</c> GiB,
/// <c>max_storage_gb</c> GiB, <c>max_gpus</c> devices). [<c>QuotaProfile::capacity_limit</c>]
/// converts them to the canonical units used throughout the enforcement path.
/// </para>
/// <para>
/// Not every dimension is measured the same way, and that difference is
/// load-bearing — see [<c>QuotaCapacityDimension::COMPUTE</c>].
/// </para>
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<QuotaCapacityDimension>))]
public readonly partial record struct QuotaCapacityDimension(string Value) : IStringEnum<QuotaCapacityDimension>
{
    /// <summary><c>vcpu</c></summary>
    public static QuotaCapacityDimension Vcpu { get; } = new("vcpu");

    /// <summary><c>ram</c></summary>
    public static QuotaCapacityDimension Ram { get; } = new("ram");

    /// <summary><c>storage</c></summary>
    public static QuotaCapacityDimension Storage { get; } = new("storage");

    /// <summary><c>gpu</c></summary>
    public static QuotaCapacityDimension Gpu { get; } = new("gpu");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "vcpu" or "ram" or "storage" or "gpu";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>vcpu</c></summary>
        public const string Vcpu = "vcpu";

        /// <summary><c>ram</c></summary>
        public const string Ram = "ram";

        /// <summary><c>storage</c></summary>
        public const string Storage = "storage";

        /// <summary><c>gpu</c></summary>
        public const string Gpu = "gpu";
    }

    static QuotaCapacityDimension IStringEnum<QuotaCapacityDimension>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator QuotaCapacityDimension(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
