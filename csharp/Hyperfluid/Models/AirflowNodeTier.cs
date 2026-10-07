// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Predefined resource tiers for the Airflow api-server/scheduler/dag-processor/
/// triggerer pods. Memory request and limit are always equal. Near-clone of the
/// Dagster webserver/daemon <c>NodeTier</c> (<c>handlers::dagsters::create_crd</c>)
/// — kept as its own type rather than shared because it is independently
/// user-facing API surface for a different resource family (same precedent as
/// <c>handlers::managed_postgresqls::tier::NodeTier</c> coexisting with Dagster's).
/// </summary>
/// <remarks>
/// <para>
/// The catalogue starts at <c>Micro</c>, one tier above Dagster's: there is no
/// <c>Nano</c>. 512Mi cannot hold an Airflow 3 triggerer, which pairs an asyncio
/// loop with its own uvicorn log server and settles at ~620Mi *idle, with zero
/// DAGs loaded* (measured against a 1Gi limit; under a 512Mi one it was simply
/// OOMKilled on the way there, at ~490Mi). Every environment created at Nano
/// with <c>triggerer_enabled</c> (the default) therefore crash-looped from birth —
/// the tier could never schedule, so it was removed rather than documented as
/// a trap. Keep the smallest tier clear of the triggerer's idle floor when
/// revising these numbers.
/// </para>
/// <para>
/// Published as <c>AirflowNodeTier</c>, not <c>NodeTier</c>: Dagster
/// (<c>handlers::dagsters::create_crd</c>) and ManagedPostgreSQL
/// (<c>handlers::managed_postgresqls::tier</c>) each declare an enum of that same
/// name, and utoipa keys <c>components.schemas</c> by the type's short name — so
/// the three silently collapsed into one schema and Dagster's won. That was
/// invisible while all three listed the same variants; dropping <c>Nano</c> here
/// makes it load-bearing, because the shared schema would otherwise keep
/// advertising a tier this endpoint now rejects with a 422.
/// </para>
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AirflowNodeTier>))]
public readonly partial record struct AirflowNodeTier(string Value) : IStringEnum<AirflowNodeTier>
{
    /// <summary><c>micro</c></summary>
    public static AirflowNodeTier Micro { get; } = new("micro");

    /// <summary><c>small</c></summary>
    public static AirflowNodeTier Small { get; } = new("small");

    /// <summary><c>medium</c></summary>
    public static AirflowNodeTier Medium { get; } = new("medium");

    /// <summary><c>large</c></summary>
    public static AirflowNodeTier Large { get; } = new("large");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "micro" or "small" or "medium" or "large";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>micro</c></summary>
        public const string Micro = "micro";

        /// <summary><c>small</c></summary>
        public const string Small = "small";

        /// <summary><c>medium</c></summary>
        public const string Medium = "medium";

        /// <summary><c>large</c></summary>
        public const string Large = "large";
    }

    static AirflowNodeTier IStringEnum<AirflowNodeTier>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AirflowNodeTier(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
