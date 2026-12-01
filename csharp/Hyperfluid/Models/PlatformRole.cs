// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a platform component does for the environment (ADR-0080). Clients
/// decode it tolerantly: a later release may add a value.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PlatformRole>))]
public readonly partial record struct PlatformRole(string Value) : IStringEnum<PlatformRole>
{
    /// <summary><c>monitoring</c></summary>
    public static PlatformRole Monitoring { get; } = new("monitoring");

    /// <summary><c>health_check</c></summary>
    public static PlatformRole HealthCheck { get; } = new("health_check");

    /// <summary><c>database_operator</c></summary>
    public static PlatformRole DatabaseOperator { get; } = new("database_operator");

    /// <summary><c>kubernetes_api</c></summary>
    public static PlatformRole KubernetesApi { get; } = new("kubernetes_api");

    /// <summary><c>hyperfluid_core</c></summary>
    public static PlatformRole HyperfluidCore { get; } = new("hyperfluid_core");

    /// <summary><c>dns</c></summary>
    public static PlatformRole Dns { get; } = new("dns");

    /// <summary><c>other</c></summary>
    public static PlatformRole Other { get; } = new("other");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "monitoring"
                or "health_check"
                or "database_operator"
                or "kubernetes_api"
                or "hyperfluid_core"
                or "dns"
                or "other";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>monitoring</c></summary>
        public const string Monitoring = "monitoring";

        /// <summary><c>health_check</c></summary>
        public const string HealthCheck = "health_check";

        /// <summary><c>database_operator</c></summary>
        public const string DatabaseOperator = "database_operator";

        /// <summary><c>kubernetes_api</c></summary>
        public const string KubernetesApi = "kubernetes_api";

        /// <summary><c>hyperfluid_core</c></summary>
        public const string HyperfluidCore = "hyperfluid_core";

        /// <summary><c>dns</c></summary>
        public const string Dns = "dns";

        /// <summary><c>other</c></summary>
        public const string Other = "other";
    }

    static PlatformRole IStringEnum<PlatformRole>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PlatformRole(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
