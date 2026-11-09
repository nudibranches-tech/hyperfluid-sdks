// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a finding lets an attacker do, derived from its CWE, CVSS vector and
/// text — never stored, so a better classifier applies to every stored finding.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RiskClass>))]
public readonly partial record struct RiskClass(string Value) : IStringEnum<RiskClass>
{
    /// <summary><c>rce</c></summary>
    public static RiskClass Rce { get; } = new("rce");

    /// <summary><c>network_reachable</c></summary>
    public static RiskClass NetworkReachable { get; } = new("network_reachable");

    /// <summary><c>known_exploited</c></summary>
    public static RiskClass KnownExploited { get; } = new("known_exploited");

    /// <summary><c>privilege_escalation</c></summary>
    public static RiskClass PrivilegeEscalation { get; } = new("privilege_escalation");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "rce" or "network_reachable" or "known_exploited" or "privilege_escalation";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>rce</c></summary>
        public const string Rce = "rce";

        /// <summary><c>network_reachable</c></summary>
        public const string NetworkReachable = "network_reachable";

        /// <summary><c>known_exploited</c></summary>
        public const string KnownExploited = "known_exploited";

        /// <summary><c>privilege_escalation</c></summary>
        public const string PrivilegeEscalation = "privilege_escalation";
    }

    static RiskClass IStringEnum<RiskClass>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RiskClass(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
