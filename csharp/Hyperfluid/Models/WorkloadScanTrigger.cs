// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Wire form is snake_case (<c>first_sight</c>), matching every other API enum in
/// this module (<c>Attribution</c>, <c>ScanState</c>, <c>FlowDirection</c>, <c>FlowVerdict</c>,
/// <c>RescanScope</c>) — camelCase stays confined to the CRD's OWN
/// <c>WorkloadScanTrigger</c> (<c>hf_lib_domain_core::workload_security::scan_crd</c>),
/// a genuinely different type this crate never derives <c>Serialize</c> for on
/// the API surface (see <c>crd_trigger()</c> in <c>workload_scan_sweeper_job.rs</c>,
/// the one place the two meet).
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
