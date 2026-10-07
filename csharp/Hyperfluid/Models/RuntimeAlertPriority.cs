// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Falco's <c>priority</c> field, ordered most to least severe — the same order
/// syslog/RFC 5424 uses, which is what Falco itself follows.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RuntimeAlertPriority>))]
public readonly partial record struct RuntimeAlertPriority(string Value) : IStringEnum<RuntimeAlertPriority>
{
    /// <summary><c>emergency</c></summary>
    public static RuntimeAlertPriority Emergency { get; } = new("emergency");

    /// <summary><c>alert</c></summary>
    public static RuntimeAlertPriority Alert { get; } = new("alert");

    /// <summary><c>critical</c></summary>
    public static RuntimeAlertPriority Critical { get; } = new("critical");

    /// <summary><c>error</c></summary>
    public static RuntimeAlertPriority Error { get; } = new("error");

    /// <summary><c>warning</c></summary>
    public static RuntimeAlertPriority Warning { get; } = new("warning");

    /// <summary><c>notice</c></summary>
    public static RuntimeAlertPriority Notice { get; } = new("notice");

    /// <summary><c>informational</c></summary>
    public static RuntimeAlertPriority Informational { get; } = new("informational");

    /// <summary><c>debug</c></summary>
    public static RuntimeAlertPriority Debug { get; } = new("debug");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "emergency" or "alert" or "critical" or "error" or "warning" or "notice" or "informational" or "debug";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>emergency</c></summary>
        public const string Emergency = "emergency";

        /// <summary><c>alert</c></summary>
        public const string Alert = "alert";

        /// <summary><c>critical</c></summary>
        public const string Critical = "critical";

        /// <summary><c>error</c></summary>
        public const string Error = "error";

        /// <summary><c>warning</c></summary>
        public const string Warning = "warning";

        /// <summary><c>notice</c></summary>
        public const string Notice = "notice";

        /// <summary><c>informational</c></summary>
        public const string Informational = "informational";

        /// <summary><c>debug</c></summary>
        public const string Debug = "debug";
    }

    static RuntimeAlertPriority IStringEnum<RuntimeAlertPriority>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RuntimeAlertPriority(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
