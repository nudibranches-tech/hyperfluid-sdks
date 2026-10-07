// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Unit>))]
public readonly partial record struct Unit(string Value) : IStringEnum<Unit>
{
    /// <summary><c>cores</c></summary>
    public static Unit Cores { get; } = new("cores");

    /// <summary><c>bytes</c></summary>
    public static Unit Bytes { get; } = new("bytes");

    /// <summary><c>bytes_per_second</c></summary>
    public static Unit BytesPerSecond { get; } = new("bytes_per_second");

    /// <summary><c>percent</c></summary>
    public static Unit Percent { get; } = new("percent");

    /// <summary><c>seconds</c></summary>
    public static Unit Seconds { get; } = new("seconds");

    /// <summary><c>requests_per_second</c></summary>
    public static Unit RequestsPerSecond { get; } = new("requests_per_second");

    /// <summary><c>tokens_per_second</c></summary>
    public static Unit TokensPerSecond { get; } = new("tokens_per_second");

    /// <summary><c>count</c></summary>
    public static Unit Count { get; } = new("count");

    /// <summary><c>ops_per_second</c></summary>
    public static Unit OpsPerSecond { get; } = new("ops_per_second");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "cores"
                or "bytes"
                or "bytes_per_second"
                or "percent"
                or "seconds"
                or "requests_per_second"
                or "tokens_per_second"
                or "count"
                or "ops_per_second";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>cores</c></summary>
        public const string Cores = "cores";

        /// <summary><c>bytes</c></summary>
        public const string Bytes = "bytes";

        /// <summary><c>bytes_per_second</c></summary>
        public const string BytesPerSecond = "bytes_per_second";

        /// <summary><c>percent</c></summary>
        public const string Percent = "percent";

        /// <summary><c>seconds</c></summary>
        public const string Seconds = "seconds";

        /// <summary><c>requests_per_second</c></summary>
        public const string RequestsPerSecond = "requests_per_second";

        /// <summary><c>tokens_per_second</c></summary>
        public const string TokensPerSecond = "tokens_per_second";

        /// <summary><c>count</c></summary>
        public const string Count = "count";

        /// <summary><c>ops_per_second</c></summary>
        public const string OpsPerSecond = "ops_per_second";
    }

    static Unit IStringEnum<Unit>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Unit(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
