import {listenAlways} from "../integration/ws";
import {getModuleSettings} from "../integration/rest";
import {writable} from "svelte/store";
import type {SpaceSeperatedNamesChangeEvent} from "../integration/events";
import {localizeName} from "./localization";

export let spaceSeperatedNames = writable(false);

/**
 * Handles space seperated names if enabled.
 */
export function convertToSpacedString(name: string): string {
    return localizeName(name);
}

export function formatName(name: string, separateUnknownWords: boolean): string {
    return localizeName(name, separateUnknownWords);
}

async function updateSettings() {
    const hudSettings = await getModuleSettings("HUD");
    spaceSeperatedNames.set(hudSettings.value.find(n => n.name === "SpaceSeperatedNames")?.value as boolean ?? true);
}

listenAlways("spaceSeperatedNamesChange", (e: SpaceSeperatedNamesChangeEvent) => {
   spaceSeperatedNames.set(e.value);
});
updateSettings();
