// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Verdict on the LATEST template-setup run of the workstation's pod.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SetupOutcome>))]
public readonly partial record struct SetupOutcome(string Value) : IStringEnum<SetupOutcome>
{
    /// <summary><c>succeeded</c></summary>
    public static SetupOutcome Succeeded { get; } = new("succeeded");

    /// <summary><c>failed</c></summary>
    public static SetupOutcome Failed { get; } = new("failed");

    /// <summary><c>running</c></summary>
    public static SetupOutcome Running { get; } = new("running");

    /// <summary><c>unknown</c></summary>
    public static SetupOutcome Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "succeeded" or "failed" or "running" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>succeeded</c></summary>
        public const string Succeeded = "succeeded";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static SetupOutcome IStringEnum<SetupOutcome>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SetupOutcome(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
