// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A right an organization may allow: a grant name of Bluewarp's token. Every right is signable today.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ChannelRight>))]
public readonly partial record struct ChannelRight(string Value) : IStringEnum<ChannelRight>
{
    /// <summary><c>clipboard_to_host</c></summary>
    public static ChannelRight ClipboardToHost { get; } = new("clipboard_to_host");

    /// <summary><c>clipboard_from_host</c></summary>
    public static ChannelRight ClipboardFromHost { get; } = new("clipboard_from_host");

    /// <summary><c>file_to_host</c></summary>
    public static ChannelRight FileToHost { get; } = new("file_to_host");

    /// <summary><c>file_from_host</c></summary>
    public static ChannelRight FileFromHost { get; } = new("file_from_host");

    /// <summary><c>audio_out</c></summary>
    public static ChannelRight AudioOut { get; } = new("audio_out");

    /// <summary><c>audio_in</c></summary>
    public static ChannelRight AudioIn { get; } = new("audio_in");

    /// <summary><c>display_resize</c></summary>
    public static ChannelRight DisplayResize { get; } = new("display_resize");

    /// <summary><c>drive_to_host</c></summary>
    public static ChannelRight DriveToHost { get; } = new("drive_to_host");

    /// <summary><c>drive_from_host</c></summary>
    public static ChannelRight DriveFromHost { get; } = new("drive_from_host");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "clipboard_to_host"
                or "clipboard_from_host"
                or "file_to_host"
                or "file_from_host"
                or "audio_out"
                or "audio_in"
                or "display_resize"
                or "drive_to_host"
                or "drive_from_host";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>clipboard_to_host</c></summary>
        public const string ClipboardToHost = "clipboard_to_host";

        /// <summary><c>clipboard_from_host</c></summary>
        public const string ClipboardFromHost = "clipboard_from_host";

        /// <summary><c>file_to_host</c></summary>
        public const string FileToHost = "file_to_host";

        /// <summary><c>file_from_host</c></summary>
        public const string FileFromHost = "file_from_host";

        /// <summary><c>audio_out</c></summary>
        public const string AudioOut = "audio_out";

        /// <summary><c>audio_in</c></summary>
        public const string AudioIn = "audio_in";

        /// <summary><c>display_resize</c></summary>
        public const string DisplayResize = "display_resize";

        /// <summary><c>drive_to_host</c></summary>
        public const string DriveToHost = "drive_to_host";

        /// <summary><c>drive_from_host</c></summary>
        public const string DriveFromHost = "drive_from_host";
    }

    static ChannelRight IStringEnum<ChannelRight>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ChannelRight(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
