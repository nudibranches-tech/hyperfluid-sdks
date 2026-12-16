// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The Yggdrasil UI design tokens a catalog Style may set. Declaration order is the order of
/// <c>tokens.css</c>. <c>--ygg-focus</c> and <c>--ygg-shadow</c> are not editable in S1.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<StyleToken>))]
public readonly partial record struct StyleToken(string Value) : IStringEnum<StyleToken>
{
    /// <summary><c>surface</c></summary>
    public static StyleToken Surface { get; } = new("surface");

    /// <summary><c>surface-muted</c></summary>
    public static StyleToken SurfaceMuted { get; } = new("surface-muted");

    /// <summary><c>border</c></summary>
    public static StyleToken Border { get; } = new("border");

    /// <summary><c>text</c></summary>
    public static StyleToken Text { get; } = new("text");

    /// <summary><c>text-muted</c></summary>
    public static StyleToken TextMuted { get; } = new("text-muted");

    /// <summary><c>accent</c></summary>
    public static StyleToken Accent { get; } = new("accent");

    /// <summary><c>accent-strong</c></summary>
    public static StyleToken AccentStrong { get; } = new("accent-strong");

    /// <summary><c>on-accent</c></summary>
    public static StyleToken OnAccent { get; } = new("on-accent");

    /// <summary><c>success</c></summary>
    public static StyleToken Success { get; } = new("success");

    /// <summary><c>success-surface</c></summary>
    public static StyleToken SuccessSurface { get; } = new("success-surface");

    /// <summary><c>warning</c></summary>
    public static StyleToken Warning { get; } = new("warning");

    /// <summary><c>warning-surface</c></summary>
    public static StyleToken WarningSurface { get; } = new("warning-surface");

    /// <summary><c>danger</c></summary>
    public static StyleToken Danger { get; } = new("danger");

    /// <summary><c>danger-surface</c></summary>
    public static StyleToken DangerSurface { get; } = new("danger-surface");

    /// <summary><c>info</c></summary>
    public static StyleToken Info { get; } = new("info");

    /// <summary><c>info-surface</c></summary>
    public static StyleToken InfoSurface { get; } = new("info-surface");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "surface"
                or "surface-muted"
                or "border"
                or "text"
                or "text-muted"
                or "accent"
                or "accent-strong"
                or "on-accent"
                or "success"
                or "success-surface"
                or "warning"
                or "warning-surface"
                or "danger"
                or "danger-surface"
                or "info"
                or "info-surface";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>surface</c></summary>
        public const string Surface = "surface";

        /// <summary><c>surface-muted</c></summary>
        public const string SurfaceMuted = "surface-muted";

        /// <summary><c>border</c></summary>
        public const string Border = "border";

        /// <summary><c>text</c></summary>
        public const string Text = "text";

        /// <summary><c>text-muted</c></summary>
        public const string TextMuted = "text-muted";

        /// <summary><c>accent</c></summary>
        public const string Accent = "accent";

        /// <summary><c>accent-strong</c></summary>
        public const string AccentStrong = "accent-strong";

        /// <summary><c>on-accent</c></summary>
        public const string OnAccent = "on-accent";

        /// <summary><c>success</c></summary>
        public const string Success = "success";

        /// <summary><c>success-surface</c></summary>
        public const string SuccessSurface = "success-surface";

        /// <summary><c>warning</c></summary>
        public const string Warning = "warning";

        /// <summary><c>warning-surface</c></summary>
        public const string WarningSurface = "warning-surface";

        /// <summary><c>danger</c></summary>
        public const string Danger = "danger";

        /// <summary><c>danger-surface</c></summary>
        public const string DangerSurface = "danger-surface";

        /// <summary><c>info</c></summary>
        public const string Info = "info";

        /// <summary><c>info-surface</c></summary>
        public const string InfoSurface = "info-surface";
    }

    static StyleToken IStringEnum<StyleToken>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator StyleToken(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
