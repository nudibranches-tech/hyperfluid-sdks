// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A family of session channels, by the name the host and the platform use
/// (<c>status.read.channels</c>, <c>status.desktop.bluewarp.channels</c>).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ChannelFamily>))]
public readonly partial record struct ChannelFamily(string Value) : IStringEnum<ChannelFamily>
{
    /// <summary><c>clipboard</c></summary>
    public static ChannelFamily Clipboard { get; } = new("clipboard");

    /// <summary><c>file</c></summary>
    public static ChannelFamily File { get; } = new("file");

    /// <summary><c>audio</c></summary>
    public static ChannelFamily Audio { get; } = new("audio");

    /// <summary><c>microphone</c></summary>
    public static ChannelFamily Microphone { get; } = new("microphone");

    /// <summary><c>display</c></summary>
    public static ChannelFamily Display { get; } = new("display");

    /// <summary><c>drive</c></summary>
    public static ChannelFamily Drive { get; } = new("drive");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "clipboard" or "file" or "audio" or "microphone" or "display" or "drive";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>clipboard</c></summary>
        public const string Clipboard = "clipboard";

        /// <summary><c>file</c></summary>
        public const string File = "file";

        /// <summary><c>audio</c></summary>
        public const string Audio = "audio";

        /// <summary><c>microphone</c></summary>
        public const string Microphone = "microphone";

        /// <summary><c>display</c></summary>
        public const string Display = "display";

        /// <summary><c>drive</c></summary>
        public const string Drive = "drive";
    }

    static ChannelFamily IStringEnum<ChannelFamily>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ChannelFamily(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
