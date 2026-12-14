// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a Preview stands for the person looking at it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PreviewPower>))]
public readonly partial record struct PreviewPower(string Value) : IStringEnum<PreviewPower>
{
    /// <summary><c>starting</c></summary>
    public static PreviewPower Starting { get; } = new("starting");

    /// <summary><c>running</c></summary>
    public static PreviewPower Running { get; } = new("running");

    /// <summary><c>degraded</c></summary>
    public static PreviewPower Degraded { get; } = new("degraded");

    /// <summary><c>asleep</c></summary>
    public static PreviewPower Asleep { get; } = new("asleep");

    /// <summary><c>stopped</c></summary>
    public static PreviewPower Stopped { get; } = new("stopped");

    /// <summary><c>failed</c></summary>
    public static PreviewPower Failed { get; } = new("failed");

    /// <summary><c>removed</c></summary>
    public static PreviewPower Removed { get; } = new("removed");

    /// <summary><c>unknown</c></summary>
    public static PreviewPower Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "starting" or "running" or "degraded" or "asleep" or "stopped" or "failed" or "removed" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>starting</c></summary>
        public const string Starting = "starting";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>degraded</c></summary>
        public const string Degraded = "degraded";

        /// <summary><c>asleep</c></summary>
        public const string Asleep = "asleep";

        /// <summary><c>stopped</c></summary>
        public const string Stopped = "stopped";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>removed</c></summary>
        public const string Removed = "removed";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static PreviewPower IStringEnum<PreviewPower>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PreviewPower(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
