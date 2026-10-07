// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Grouping dimension for <c>GET .../bifrost/top</c> (ADR-0022).
/// </summary>
/// <remarks>
/// <c>Tier</c> is NOT a LogsQL grouping field — Bifrost events carry no
/// <c>sensitivity_tier</c> (classification lives in Console/Vauban, not Bifrost).
/// The inbound handler serves it by running the <c>Table</c> grouping and joining
/// each table's tier from <c>table_classifications_service</c> at read time (see
/// <c>handlers::monitoring::bifrost::get_bifrost_top</c>), which is why the
/// domain-level [<c>super::ports::BifrostConsumptionService::top</c>] method takes
/// the narrower [<c>TopGroupBy</c>] instead of this wire enum.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TopDimension>))]
public readonly partial record struct TopDimension(string Value) : IStringEnum<TopDimension>
{
    /// <summary><c>table</c></summary>
    public static TopDimension Table { get; } = new("table");

    /// <summary><c>principal</c></summary>
    public static TopDimension Principal { get; } = new("principal");

    /// <summary><c>protocol</c></summary>
    public static TopDimension Protocol { get; } = new("protocol");

    /// <summary><c>tier</c></summary>
    public static TopDimension Tier { get; } = new("tier");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "table" or "principal" or "protocol" or "tier";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>table</c></summary>
        public const string Table = "table";

        /// <summary><c>principal</c></summary>
        public const string Principal = "principal";

        /// <summary><c>protocol</c></summary>
        public const string Protocol = "protocol";

        /// <summary><c>tier</c></summary>
        public const string Tier = "tier";
    }

    static TopDimension IStringEnum<TopDimension>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TopDimension(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
