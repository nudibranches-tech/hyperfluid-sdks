// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<FlinkDeploymentAction>))]
public readonly partial record struct FlinkDeploymentAction(string Value) : IStringEnum<FlinkDeploymentAction>
{
    /// <summary><c>suspend</c></summary>
    public static FlinkDeploymentAction Suspend { get; } = new("suspend");

    /// <summary><c>resume</c></summary>
    public static FlinkDeploymentAction Resume { get; } = new("resume");

    /// <summary><c>restart</c></summary>
    public static FlinkDeploymentAction Restart { get; } = new("restart");

    /// <summary><c>upgrade_version</c></summary>
    public static FlinkDeploymentAction UpgradeVersion { get; } = new("upgrade_version");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "suspend" or "resume" or "restart" or "upgrade_version";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>suspend</c></summary>
        public const string Suspend = "suspend";

        /// <summary><c>resume</c></summary>
        public const string Resume = "resume";

        /// <summary><c>restart</c></summary>
        public const string Restart = "restart";

        /// <summary><c>upgrade_version</c></summary>
        public const string UpgradeVersion = "upgrade_version";
    }

    static FlinkDeploymentAction IStringEnum<FlinkDeploymentAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator FlinkDeploymentAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
