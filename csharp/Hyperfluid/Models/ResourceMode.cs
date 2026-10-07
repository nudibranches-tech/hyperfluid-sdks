// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Governs what happens with the CPU rightsizing recommendation (#3635)
/// computed for this app every 6h from its measured p95 CPU usage.
/// </summary>
/// <remarks>
/// <para>
/// This is a display/action policy read by the console — the operator never
/// reads it, and it changes nothing about what gets rendered into the
/// Deployment. <c>workload.resources</c> (request/limit/entitlement) remains the
/// only spec the scheduler and the operator act on.
/// </para>
/// <para>
/// - <c>Manual</c> — the recommendation is measured (see
///   <c>container_app_rightsizing_recommendations</c>) but never surfaced.
/// - <c>Advisory</c> (default) — the console shows a banner with the measured
///   value and, for an under-sized app, a one-click path to the next tier;
///   the customer decides whether to apply it.
/// - <c>Managed</c> — reserved for #3637 (the platform applies the
///   recommendation automatically). Not implemented yet: the console
///   currently treats <c>Managed</c> the same as <c>Manual</c> (no surface) rather
///   than pretending to manage something no job acts on.
/// </para>
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ResourceMode>))]
public readonly partial record struct ResourceMode(string Value) : IStringEnum<ResourceMode>
{
    /// <summary><c>manual</c></summary>
    public static ResourceMode Manual { get; } = new("manual");

    /// <summary><c>advisory</c></summary>
    public static ResourceMode Advisory { get; } = new("advisory");

    /// <summary><c>managed</c></summary>
    public static ResourceMode Managed { get; } = new("managed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "manual" or "advisory" or "managed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>manual</c></summary>
        public const string Manual = "manual";

        /// <summary><c>advisory</c></summary>
        public const string Advisory = "advisory";

        /// <summary><c>managed</c></summary>
        public const string Managed = "managed";
    }

    static ResourceMode IStringEnum<ResourceMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ResourceMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
