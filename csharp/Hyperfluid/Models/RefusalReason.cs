// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why the dock's policy refuses a request.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RefusalReason>))]
public readonly partial record struct RefusalReason(string Value) : IStringEnum<RefusalReason>
{
    /// <summary><c>grant</c></summary>
    public static RefusalReason Grant { get; } = new("grant");

    /// <summary><c>read_only</c></summary>
    public static RefusalReason ReadOnly { get; } = new("read_only");

    /// <summary><c>exposure</c></summary>
    public static RefusalReason Exposure { get; } = new("exposure");

    /// <summary><c>sensitivity</c></summary>
    public static RefusalReason Sensitivity { get; } = new("sensitivity");

    /// <summary><c>labels</c></summary>
    public static RefusalReason Labels { get; } = new("labels");

    /// <summary><c>office_hours</c></summary>
    public static RefusalReason OfficeHours { get; } = new("office_hours");

    /// <summary><c>impersonation</c></summary>
    public static RefusalReason Impersonation { get; } = new("impersonation");

    /// <summary><c>maintenance</c></summary>
    public static RefusalReason Maintenance { get; } = new("maintenance");

    /// <summary><c>agent_scope</c></summary>
    public static RefusalReason AgentScope { get; } = new("agent_scope");

    /// <summary><c>agent_verdict</c></summary>
    public static RefusalReason AgentVerdict { get; } = new("agent_verdict");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "grant"
                or "read_only"
                or "exposure"
                or "sensitivity"
                or "labels"
                or "office_hours"
                or "impersonation"
                or "maintenance"
                or "agent_scope"
                or "agent_verdict";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>grant</c></summary>
        public const string Grant = "grant";

        /// <summary><c>read_only</c></summary>
        public const string ReadOnly = "read_only";

        /// <summary><c>exposure</c></summary>
        public const string Exposure = "exposure";

        /// <summary><c>sensitivity</c></summary>
        public const string Sensitivity = "sensitivity";

        /// <summary><c>labels</c></summary>
        public const string Labels = "labels";

        /// <summary><c>office_hours</c></summary>
        public const string OfficeHours = "office_hours";

        /// <summary><c>impersonation</c></summary>
        public const string Impersonation = "impersonation";

        /// <summary><c>maintenance</c></summary>
        public const string Maintenance = "maintenance";

        /// <summary><c>agent_scope</c></summary>
        public const string AgentScope = "agent_scope";

        /// <summary><c>agent_verdict</c></summary>
        public const string AgentVerdict = "agent_verdict";
    }

    static RefusalReason IStringEnum<RefusalReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RefusalReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
