// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * Audit payload for one channel fact of a Bluewarp session, copied from the host's event log by the console's poller. The actor
 * is the session's owner. Never content: the host does not send any.
 */
export interface VirtualDesktopChannelLog {
  /** Bytes transferred (clipboard, file). */
  bytes?: number | null | undefined;
  bytesRead?: number | null | undefined;
  bytesWritten?: number | null | undefined;
  /**
   * `to_host` or `from_host` (transfers, sound; the microphone is
   * `audio.start` / `audio.stop` with `to_host`).
   */
  dir?: string | null | undefined;
  /** How many directories they are in, when more than one. */
  directories?: number | null | undefined;
  /**
   * A directory, relative to the shared folder: a `drive.io` that sums
   * several files closed in or under it (same bounds as `name`).
   */
  directory?: string | null | undefined;
  /**
   * UUIDv5 of the fact's place in the host's log (VM uid, host boot,
   * `seq`): the same fact read twice (a retried poll, a console that
   * stopped before it saved its cursor) carries the same id, which the
   * audit pipeline publishes as the record id.
   */
  eventId?: string | null | undefined;
  /**
   * The channel family a `channel.violation` names (`clipboard`, `file`,
   * `audio`, `drive`…).
   */
  family?: string | null | undefined;
  /** How many files such a `drive.io` sums, exactly. */
  files?: number | null | undefined;
  harborId: string;
  /** The host's clock when it recorded the fact. */
  hostTime: Date;
  /** The host's event kind. */
  kind: string;
  /**
   * A transferred file's name, or a shared folder's name (at most 512
   * bytes; control, bidi and invisible characters removed).
   */
  name?: string | null | undefined;
  /**
   * The names of the files in `directory`: at most 64, 2 KiB together, each
   * cleaned like `name`.
   */
  names?: string[] | null | undefined;
  /** How many files of `directory` are not in `names`, when some are not. */
  namesOmitted?: number | null | undefined;
  /**
   * The path of one file, relative to the shared folder (`drive.io` of a
   * single file; same bounds). Never a directory: see `directory`.
   */
  path?: string | null | undefined;
  /** The shared folder is mounted read-only. */
  readOnly?: boolean | null | undefined;
  /**
   * `<harbor slug>/<virtual machine id>`, so the audit-log API's
   * `resource_id` filter reaches the desktop's channel facts.
   */
  resourceId: string;
  /**
   * The outcome of a transfer (`stored`, `complete`, `refused:too_large`…),
   * or what a `channel.violation` broke.
   */
  result?: string | null | undefined;
  sessionId: string;
  /**
   * Lowercase hex SHA-256 of what was transferred (clipboard, file
   * transfer). The host computes none for the shared folder (`drive.io`).
   */
  sha256?: string | null | undefined;
  virtualMachineId: string;
}

/** Converts `VirtualDesktopChannelLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopChannelLogSerializer = {
  parse(json: any, path = "$"): VirtualDesktopChannelLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bytes",
        "bytes_read",
        "bytes_written",
        "dir",
        "directories",
        "directory",
        "event_id",
        "family",
        "files",
        "harbor_id",
        "host_time",
        "kind",
        "name",
        "names",
        "names_omitted",
        "path",
        "read_only",
        "resource_id",
        "result",
        "session_id",
        "sha256",
        "virtual_machine_id",
      ]),
      bytes:
        json["bytes"] != null
          ? decodeInteger(json["bytes"], path, "bytes")
          : json["bytes"],
      bytesRead:
        json["bytes_read"] != null
          ? decodeInteger(json["bytes_read"], path, "bytes_read")
          : json["bytes_read"],
      bytesWritten:
        json["bytes_written"] != null
          ? decodeInteger(json["bytes_written"], path, "bytes_written")
          : json["bytes_written"],
      dir: json["dir"] != null ? decodeString(json["dir"], path, "dir") : json["dir"],
      directories:
        json["directories"] != null
          ? decodeInteger(json["directories"], path, "directories")
          : json["directories"],
      directory:
        json["directory"] != null
          ? decodeString(json["directory"], path, "directory")
          : json["directory"],
      eventId:
        json["event_id"] != null
          ? decodeString(json["event_id"], path, "event_id")
          : json["event_id"],
      family:
        json["family"] != null
          ? decodeString(json["family"], path, "family")
          : json["family"],
      files:
        json["files"] != null
          ? decodeInteger(json["files"], path, "files")
          : json["files"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      hostTime: decodeDateTime(json["host_time"], path, "host_time"),
      kind: decodeString(json["kind"], path, "kind"),
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      names:
        json["names"] != null
          ? decodeList(json["names"], path, "names", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["names"],
      namesOmitted:
        json["names_omitted"] != null
          ? decodeInteger(json["names_omitted"], path, "names_omitted")
          : json["names_omitted"],
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      readOnly:
        json["read_only"] != null
          ? decodeBoolean(json["read_only"], path, "read_only")
          : json["read_only"],
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      result:
        json["result"] != null
          ? decodeString(json["result"], path, "result")
          : json["result"],
      sessionId: decodeString(json["session_id"], path, "session_id"),
      sha256:
        json["sha256"] != null
          ? decodeString(json["sha256"], path, "sha256")
          : json["sha256"],
      virtualMachineId: decodeString(
        json["virtual_machine_id"],
        path,
        "virtual_machine_id"
      ),
    };
  },

  serialize(value: VirtualDesktopChannelLog): any {
    return {
      ...extraProperties(value, [
        "bytes",
        "bytesRead",
        "bytesWritten",
        "dir",
        "directories",
        "directory",
        "eventId",
        "family",
        "files",
        "harborId",
        "hostTime",
        "kind",
        "name",
        "names",
        "namesOmitted",
        "path",
        "readOnly",
        "resourceId",
        "result",
        "sessionId",
        "sha256",
        "virtualMachineId",
      ]),
      bytes: value.bytes,
      bytes_read: value.bytesRead,
      bytes_written: value.bytesWritten,
      dir: value.dir,
      directories: value.directories,
      directory: value.directory,
      event_id: value.eventId,
      family: value.family,
      files: value.files,
      harbor_id: value.harborId,
      host_time: value.hostTime,
      kind: value.kind,
      name: value.name,
      names: value.names,
      names_omitted: value.namesOmitted,
      path: value.path,
      read_only: value.readOnly,
      resource_id: value.resourceId,
      result: value.result,
      session_id: value.sessionId,
      sha256: value.sha256,
      virtual_machine_id: value.virtualMachineId,
    };
  },
};
