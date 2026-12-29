// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>application</c> runs one job; <c>session</c> is a cluster that takes SQL.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<FlinkDeploymentModeDto>))]
public readonly partial record struct FlinkDeploymentModeDto(string Value) : IStringEnum<FlinkDeploymentModeDto>
{
    /// <summary><c>application</c></summary>
    public static FlinkDeploymentModeDto Application { get; } = new("application");

    /// <summary><c>session</c></summary>
    public static FlinkDeploymentModeDto Session { get; } = new("session");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "application" or "session";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>application</c></summary>
        public const string Application = "application";

        /// <summary><c>session</c></summary>
        public const string Session = "session";
    }

    static FlinkDeploymentModeDto IStringEnum<FlinkDeploymentModeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator FlinkDeploymentModeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
