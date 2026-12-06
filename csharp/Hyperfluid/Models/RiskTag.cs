// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One reason a permission is risky. A permission carries zero or more; none
/// means an ordinary action.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RiskTag>))]
public readonly partial record struct RiskTag(string Value) : IStringEnum<RiskTag>
{
    /// <summary><c>reads_data</c></summary>
    public static RiskTag ReadsData { get; } = new("reads_data");

    /// <summary><c>reads_secrets</c></summary>
    public static RiskTag ReadsSecrets { get; } = new("reads_secrets");

    /// <summary><c>deletes</c></summary>
    public static RiskTag Deletes { get; } = new("deletes");

    /// <summary><c>owner_level</c></summary>
    public static RiskTag OwnerLevel { get; } = new("owner_level");

    /// <summary><c>billable</c></summary>
    public static RiskTag Billable { get; } = new("billable");

    /// <summary><c>mints_durable</c></summary>
    public static RiskTag MintsDurable { get; } = new("mints_durable");

    /// <summary><c>changes_access</c></summary>
    public static RiskTag ChangesAccess { get; } = new("changes_access");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "reads_data"
                or "reads_secrets"
                or "deletes"
                or "owner_level"
                or "billable"
                or "mints_durable"
                or "changes_access";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>reads_data</c></summary>
        public const string ReadsData = "reads_data";

        /// <summary><c>reads_secrets</c></summary>
        public const string ReadsSecrets = "reads_secrets";

        /// <summary><c>deletes</c></summary>
        public const string Deletes = "deletes";

        /// <summary><c>owner_level</c></summary>
        public const string OwnerLevel = "owner_level";

        /// <summary><c>billable</c></summary>
        public const string Billable = "billable";

        /// <summary><c>mints_durable</c></summary>
        public const string MintsDurable = "mints_durable";

        /// <summary><c>changes_access</c></summary>
        public const string ChangesAccess = "changes_access";
    }

    static RiskTag IStringEnum<RiskTag>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RiskTag(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
