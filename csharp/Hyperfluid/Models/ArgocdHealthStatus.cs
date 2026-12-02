// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdHealthStatus>))]
public readonly partial record struct ArgocdHealthStatus(string Value) : IStringEnum<ArgocdHealthStatus>
{
    /// <summary><c>healthy</c></summary>
    public static ArgocdHealthStatus Healthy { get; } = new("healthy");

    /// <summary><c>progressing</c></summary>
    public static ArgocdHealthStatus Progressing { get; } = new("progressing");

    /// <summary><c>degraded</c></summary>
    public static ArgocdHealthStatus Degraded { get; } = new("degraded");

    /// <summary><c>suspended</c></summary>
    public static ArgocdHealthStatus Suspended { get; } = new("suspended");

    /// <summary><c>missing</c></summary>
    public static ArgocdHealthStatus Missing { get; } = new("missing");

    /// <summary><c>unknown</c></summary>
    public static ArgocdHealthStatus Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "healthy" or "progressing" or "degraded" or "suspended" or "missing" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>healthy</c></summary>
        public const string Healthy = "healthy";

        /// <summary><c>progressing</c></summary>
        public const string Progressing = "progressing";

        /// <summary><c>degraded</c></summary>
        public const string Degraded = "degraded";

        /// <summary><c>suspended</c></summary>
        public const string Suspended = "suspended";

        /// <summary><c>missing</c></summary>
        public const string Missing = "missing";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static ArgocdHealthStatus IStringEnum<ArgocdHealthStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdHealthStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
