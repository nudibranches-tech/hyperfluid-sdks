// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The five states every product's own phase words fold into
/// (<c>inventory_status</c> in the database).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InventoryStatus>))]
public readonly partial record struct InventoryStatus(string Value) : IStringEnum<InventoryStatus>
{
    /// <summary><c>running</c></summary>
    public static InventoryStatus Running { get; } = new("running");

    /// <summary><c>in_progress</c></summary>
    public static InventoryStatus InProgress { get; } = new("in_progress");

    /// <summary><c>failing</c></summary>
    public static InventoryStatus Failing { get; } = new("failing");

    /// <summary><c>stopped</c></summary>
    public static InventoryStatus Stopped { get; } = new("stopped");

    /// <summary><c>unknown</c></summary>
    public static InventoryStatus Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "running" or "in_progress" or "failing" or "stopped" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>in_progress</c></summary>
        public const string InProgress = "in_progress";

        /// <summary><c>failing</c></summary>
        public const string Failing = "failing";

        /// <summary><c>stopped</c></summary>
        public const string Stopped = "stopped";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static InventoryStatus IStringEnum<InventoryStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InventoryStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
