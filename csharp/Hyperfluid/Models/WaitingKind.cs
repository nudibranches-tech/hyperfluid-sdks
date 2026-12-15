// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why no runner took a Build's image job yet, read from the forge's runners (<c>ForgejoRunner</c>).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<WaitingKind>))]
public readonly partial record struct WaitingKind(string Value) : IStringEnum<WaitingKind>
{
    /// <summary><c>no_runner</c></summary>
    public static WaitingKind NoRunner { get; } = new("no_runner");

    /// <summary><c>runner_unschedulable</c></summary>
    public static WaitingKind RunnerUnschedulable { get; } = new("runner_unschedulable");

    /// <summary><c>runner_offline</c></summary>
    public static WaitingKind RunnerOffline { get; } = new("runner_offline");

    /// <summary><c>queued</c></summary>
    public static WaitingKind Queued { get; } = new("queued");

    /// <summary><c>unknown</c></summary>
    public static WaitingKind Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "no_runner" or "runner_unschedulable" or "runner_offline" or "queued" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>no_runner</c></summary>
        public const string NoRunner = "no_runner";

        /// <summary><c>runner_unschedulable</c></summary>
        public const string RunnerUnschedulable = "runner_unschedulable";

        /// <summary><c>runner_offline</c></summary>
        public const string RunnerOffline = "runner_offline";

        /// <summary><c>queued</c></summary>
        public const string Queued = "queued";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static WaitingKind IStringEnum<WaitingKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator WaitingKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
