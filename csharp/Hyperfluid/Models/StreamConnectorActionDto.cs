// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<StreamConnectorActionDto>))]
public readonly partial record struct StreamConnectorActionDto(string Value) : IStringEnum<StreamConnectorActionDto>
{
    /// <summary><c>pause</c></summary>
    public static StreamConnectorActionDto Pause { get; } = new("pause");

    /// <summary><c>resume</c></summary>
    public static StreamConnectorActionDto Resume { get; } = new("resume");

    /// <summary><c>stop</c></summary>
    public static StreamConnectorActionDto Stop { get; } = new("stop");

    /// <summary><c>restart</c></summary>
    public static StreamConnectorActionDto Restart { get; } = new("restart");

    /// <summary><c>resnapshot</c></summary>
    public static StreamConnectorActionDto Resnapshot { get; } = new("resnapshot");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pause" or "resume" or "stop" or "restart" or "resnapshot";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pause</c></summary>
        public const string Pause = "pause";

        /// <summary><c>resume</c></summary>
        public const string Resume = "resume";

        /// <summary><c>stop</c></summary>
        public const string Stop = "stop";

        /// <summary><c>restart</c></summary>
        public const string Restart = "restart";

        /// <summary><c>resnapshot</c></summary>
        public const string Resnapshot = "resnapshot";
    }

    static StreamConnectorActionDto IStringEnum<StreamConnectorActionDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator StreamConnectorActionDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
