// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What triggered a scan.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<WorkloadScanTrigger>))]
public readonly partial record struct WorkloadScanTrigger(string Value) : IStringEnum<WorkloadScanTrigger>
{
    /// <summary><c>first_sight</c></summary>
    public static WorkloadScanTrigger FirstSight { get; } = new("first_sight");

    /// <summary><c>scheduled</c></summary>
    public static WorkloadScanTrigger Scheduled { get; } = new("scheduled");

    /// <summary><c>manual</c></summary>
    public static WorkloadScanTrigger Manual { get; } = new("manual");

    /// <summary><c>db_update</c></summary>
    public static WorkloadScanTrigger DbUpdate { get; } = new("db_update");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "first_sight" or "scheduled" or "manual" or "db_update";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>first_sight</c></summary>
        public const string FirstSight = "first_sight";

        /// <summary><c>scheduled</c></summary>
        public const string Scheduled = "scheduled";

        /// <summary><c>manual</c></summary>
        public const string Manual = "manual";

        /// <summary><c>db_update</c></summary>
        public const string DbUpdate = "db_update";
    }

    static WorkloadScanTrigger IStringEnum<WorkloadScanTrigger>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator WorkloadScanTrigger(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
