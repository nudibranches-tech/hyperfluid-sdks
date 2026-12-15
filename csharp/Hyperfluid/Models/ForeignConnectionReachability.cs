// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether the environment's task pods have a network path to a foreign row's
/// host and port, read from what the operator renders (C26). Advisory only
/// (D11): never a control.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ForeignConnectionReachability>))]
public readonly partial record struct ForeignConnectionReachability(string Value)
    : IStringEnum<ForeignConnectionReachability>
{
    /// <summary><c>open</c></summary>
    public static ForeignConnectionReachability Open { get; } = new("open");

    /// <summary><c>no_path</c></summary>
    public static ForeignConnectionReachability NoPath { get; } = new("no_path");

    /// <summary><c>disabled_by_rule</c></summary>
    public static ForeignConnectionReachability DisabledByRule { get; } = new("disabled_by_rule");

    /// <summary><c>unknown</c></summary>
    public static ForeignConnectionReachability Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "open" or "no_path" or "disabled_by_rule" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>open</c></summary>
        public const string Open = "open";

        /// <summary><c>no_path</c></summary>
        public const string NoPath = "no_path";

        /// <summary><c>disabled_by_rule</c></summary>
        public const string DisabledByRule = "disabled_by_rule";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static ForeignConnectionReachability IStringEnum<ForeignConnectionReachability>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ForeignConnectionReachability(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
